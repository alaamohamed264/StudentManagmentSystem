public class Main {
    public static void main(String[] args) {
        // ده بينادي على الميثود اللي بتشغل الواجهة اللي إنتي صممتيها
        // وبكده بنربط شغل التيم كله ببعضه
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                GUI_Design.main(null); 
            }
        });
    }
}