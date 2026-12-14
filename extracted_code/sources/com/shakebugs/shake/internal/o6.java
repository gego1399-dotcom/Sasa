package com.shakebugs.shake.internal;

import android.text.TextUtils;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.report.ShakeFile;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class o6 {
    public File a(ShakeReport shakeReport, File file) {
        if (!TextUtils.isEmpty(shakeReport.getLocalScreenshot())) {
            File file2 = new File(shakeReport.getLocalScreenshot());
            File file3 = new File(file, "screenshot.jpeg");
            C2723b2.a(file2, file3, false);
            shakeReport.setLocalScreenshot(file3.getAbsolutePath());
        }
        if (!TextUtils.isEmpty(shakeReport.getLocalVideo())) {
            File file4 = new File(shakeReport.getLocalVideo());
            File file5 = new File(file, "video.mp4");
            C2723b2.a(file4, file5, false);
            shakeReport.setLocalVideo(file5.getAbsolutePath());
        }
        List<ShakeFile> localFiles = shakeReport.getLocalFiles();
        ArrayList arrayList = new ArrayList(shakeReport.getLocalFiles());
        for (int i10 = 0; i10 < localFiles.size(); i10++) {
            ShakeFile shakeFile = localFiles.get(i10);
            File file6 = shakeFile.getFile();
            File file7 = new File(file, shakeFile.getName() + "." + C2723b2.a(file6));
            if (shakeFile.exists()) {
                C2723b2.a(file6, file7, false);
                shakeFile.setFile(file7);
            } else {
                arrayList.remove(shakeFile);
            }
        }
        File file8 = new File(file, "report.object");
        a(file8, shakeReport);
        return file8;
    }

    public ShakeReport b(File file) {
        return a(file);
    }

    private void a(File file, ShakeReport shakeReport) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(shakeReport);
            objectOutputStream.close();
            fileOutputStream.close();
        } catch (Exception e10) {
            d4.a("Failed to serialize report", e10);
        }
    }

    private ShakeReport a(File file) {
        FileInputStream fileInputStream;
        ObjectInputStream objectInputStream;
        ShakeReport shakeReport;
        ShakeReport shakeReport2 = null;
        try {
            fileInputStream = new FileInputStream(file);
            objectInputStream = new ObjectInputStream(fileInputStream);
            shakeReport = (ShakeReport) objectInputStream.readObject();
        } catch (Exception e10) {
            e = e10;
        }
        try {
            objectInputStream.close();
            fileInputStream.close();
            return shakeReport;
        } catch (Exception e11) {
            e = e11;
            shakeReport2 = shakeReport;
            d4.a("Failed to deserialize report", e);
            return shakeReport2;
        }
    }
}
