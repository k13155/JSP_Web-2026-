package board;

public class BoardDTO {

   private int num;
   private String writer;
   private String email;
   private String Subject;
   private String Password;
   private String reg_date;
   private int Ref; // 글번호 -> 글번호를 참고해서 메인 글의 갯수(원글과 모든 답글 전체)
   private int Re_step; // 댓글의 번호를 추출하기 위한 글순서 (숫자가 클수록 아래로 표시)
   private int Re_level; // 최신 댓글을 추출하기 위한 글순서 (0=원글 1=댓글 2=대댓글) 
   private int Readcount; // 조회수
   private String Content; // 내용
   public int getNum() {
      return num;
   }
   public void setNum(int num) {
      this.num = num;
   }
   public String getWriter() {
      return writer;
   }
   public void setWriter(String writer) {
      this.writer = writer;
   }
   public String getEmail() {
      return email;
   }
   public void setEmail(String email) {
      this.email = email;
   }
   public String getSubject() {
      return Subject;
   }
   public void setSubject(String subject) {
      Subject = subject;
   }
   public String getPassword() {
      return Password;
   }
   public void setPassword(String password) {
      Password = password;
   }
   public String getReg_date() {
      return reg_date;
   }
   public void setReg_date(String reg_date) {
      this.reg_date = reg_date;
   }
   public int getRef() {
      return Ref;
   }
   public void setRef(int ref) {
      Ref = ref;
   }
   public int getRe_step() {
      return Re_step;
   }
   public void setRe_step(int re_step) {
      Re_step = re_step;
   }
   public int getRe_level() {
      return Re_level;
   }
   public void setRe_level(int re_level) {
      Re_level = re_level;
   }
   public int getReadcount() {
      return Readcount;
   }
   public void setReadcount(int readcount) {
      Readcount = readcount;
   }
   public String getContent() {
      return Content;
   }
   public void setContent(String content) {
      Content = content;
   }

}
