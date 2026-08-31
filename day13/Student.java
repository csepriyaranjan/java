class Student{

    String name;

    int marksHindi ;
    int marksEng;
    int marksPhy;
    int marksChem;
    int marksBio;

    Student(){
        this("unknown",0,0,0,0,0);
    }

    Student(String name,int marksHindi,int marksEng,int marksPhy,int marksChem,int marksBio){
        this.name = name;
        this.marksHindi = marksHindi;
        this.marksEng = marksEng;
        this.marksPhy = marksPhy;
        this.marksChem = marksChem;
        this.marksBio = marksBio;

    }

    public int totalMarks(){
        return marksHindi + marksEng + marksPhy + marksChem + marksBio;
    }

    public boolean isPassed(){
        return marksHindi >= 35 && marksEng >= 35 && marksPhy >= 35 && marksChem >= 35 && marksBio >= 35;
    }

}