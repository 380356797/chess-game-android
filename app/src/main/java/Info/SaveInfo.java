package Info;

import android.content.Context;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import AICore.KnowledgeBase;
import AICore.TransformTable;

public class SaveInfo {
    private static File saveDir;

    public static void init(Context context) {
        saveDir = context.getExternalFilesDir(null);
        if (saveDir == null) {
            saveDir = context.getFilesDir();
        }
    }

    public static void SerializeChessInfo(ChessInfo chessInfo, String name) throws Exception {
        ObjectOutputStream oo = new ObjectOutputStream(new FileOutputStream(new File(saveDir, name)));
        oo.writeObject(chessInfo);
        oo.close();
    }

    public static ChessInfo DeserializeChessInfo(String name) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File(saveDir, name)));
        ChessInfo chessInfo = (ChessInfo) ois.readObject();
        return chessInfo;
    }

    public static void SerializeInfoSet(InfoSet infoSet, String name) throws Exception {
        ObjectOutputStream oo = new ObjectOutputStream(new FileOutputStream(new File(saveDir, name)));
        oo.writeObject(infoSet);
        oo.close();
    }

    public static InfoSet DeserializeInfoSet(String name) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File(saveDir, name)));
        InfoSet infoSet = (InfoSet) ois.readObject();
        return infoSet;
    }

    public static void SerializeKnowledgeBase(KnowledgeBase knowledgeBase, String name) throws Exception {
        ObjectOutputStream oo = new ObjectOutputStream(new FileOutputStream(new File(saveDir, name)));
        oo.writeObject(knowledgeBase);
        oo.close();
    }

    public static KnowledgeBase DeserializeKnowledgeBase(String name) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File(saveDir, name)));
        KnowledgeBase knowledgeBase = (KnowledgeBase) ois.readObject();
        return knowledgeBase;
    }

    public static void SerializeTransformTable(TransformTable transformTable, String name) throws Exception {
        ObjectOutputStream oo = new ObjectOutputStream(new FileOutputStream(new File(saveDir, name)));
        oo.writeObject(transformTable);
        oo.close();
    }

    public static TransformTable DeserializeTransformTable(String name) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File(saveDir, name)));
        TransformTable transformTable = (TransformTable) ois.readObject();
        return transformTable;
    }

    public static boolean fileIsExists(String strFile) {
        try {
            return new File(saveDir, strFile).exists();
        } catch (Exception e) {
            return false;
        }
    }
}
