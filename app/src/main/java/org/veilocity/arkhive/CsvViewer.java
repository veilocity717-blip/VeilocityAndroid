package org.veilocity.arkhive;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/** Bounded, read-only offline CSV preview (RFC 4180-style quoted fields). */
final class CsvViewer {
  private static final int MAX_BYTES=6*1024*1024, MAX_ROWS=1000, MAX_COLS=80, MAX_CELLS=50000;
  private CsvViewer(){}
  static String page(InputStream source,String filename)throws IOException {
    ByteArrayOutputStream bytes=new ByteArrayOutputStream();byte[] buf=new byte[8192];int n;
    while((n=source.read(buf))!=-1){if(bytes.size()+n>MAX_BYTES)throw new IOException("CSV exceeds the 6 MB preview limit");bytes.write(buf,0,n);}
    String csv=new String(bytes.toByteArray(),StandardCharsets.UTF_8);
    if(csv.startsWith("\uFEFF"))csv=csv.substring(1);
    List<List<String>> rows=new ArrayList<>();List<String> row=new ArrayList<>();StringBuilder field=new StringBuilder();
    boolean quoted=false, afterQuote=false, truncated=false;int cells=0;
    for(int i=0;i<csv.length();i++){
      char c=csv.charAt(i);
      if(quoted){if(c=='"'){if(i+1<csv.length()&&csv.charAt(i+1)=='"'){field.append('"');i++;}else{quoted=false;afterQuote=true;}}else field.append(c);}
      else if(c=='"'&&field.length()==0&&!afterQuote){quoted=true;}
      else if(c==','||c=='\n'||c=='\r'){
        if(row.size()<MAX_COLS)row.add(field.toString());else truncated=true;
        cells++;field.setLength(0);afterQuote=false;
        if(c!=',') { // record boundary
          if(rows.size()<MAX_ROWS&&cells<=MAX_CELLS)rows.add(row);else truncated=true;
          row=new ArrayList<>();
          if(c=='\r'&&i+1<csv.length()&&csv.charAt(i+1)=='\n')i++;
          if(rows.size()>=MAX_ROWS||cells>=MAX_CELLS){truncated=true;break;}
        }
      }else{field.append(c);afterQuote=false;}
    }
    if(!truncated&&(!row.isEmpty()||field.length()>0||afterQuote)){
      if(row.size()<MAX_COLS)row.add(field.toString());else truncated=true;
      if(rows.size()<MAX_ROWS&&cells<MAX_CELLS)rows.add(row);else truncated=true;
    }
    StringBuilder html=new StringBuilder("<!doctype html><html><head><meta charset='utf-8'><meta name='viewport' content='width=device-width,initial-scale=1'><style>body{background:#f8ead8;color:#51473c;font:15px system-ui;margin:18px}h2{overflow-wrap:anywhere}section{overflow:auto;max-height:80vh;border:1px solid #b9a78d;border-radius:8px}table{border-collapse:collapse;background:#fff;white-space:pre-wrap}td,th{border:1px solid #ddd;padding:7px 10px;min-width:70px;max-width:400px;overflow-wrap:anywhere;vertical-align:top}th{background:#eee3d3;position:sticky;top:0}tr:nth-child(even){background:#faf7f2}.muted{opacity:.75}</style></head><body><h2>");
    html.append(XlsxViewer.esc(filename)).append("</h2><p class='muted'>Offline, read-only CSV preview</p><section><table><thead><tr><th>#</th>");
    int cols=0;for(List<String> r:rows)cols=Math.max(cols,r.size());
    for(int c=0;c<cols;c++)html.append("<th>").append(XlsxViewer.colLabel(c)).append("</th>");
    html.append("</tr></thead><tbody>");
    for(int r=0;r<rows.size();r++){html.append("<tr><th>").append(r+1).append("</th>");List<String> values=rows.get(r);for(int c=0;c<cols;c++)html.append("<td>").append(c<values.size()?XlsxViewer.esc(values.get(c)):"").append("</td>");html.append("</tr>");}
    html.append("</tbody></table></section>");if(truncated)html.append("<p>Preview limited to 1,000 rows, 80 columns and 50,000 cells. The original file is unchanged.</p>");
    return html.append("</body></html>").toString();
  }
}
