package com.shakebugs.shake.internal;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class b4 {
    public final void a(List data, File file) {
        Intrinsics.d(data, "data");
        Intrinsics.d(file, "file");
        if (!file.exists()) {
            file.createNewFile();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        PrintWriter printWriter = new PrintWriter(fileOutputStream);
        Iterator it = data.iterator();
        while (it.hasNext()) {
            printWriter.println((String) it.next());
        }
        printWriter.close();
        fileOutputStream.flush();
        fileOutputStream.close();
    }

    public final List b(File file) {
        Intrinsics.d(file, "file");
        if (!file.exists()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        while (true) {
            String readLine = bufferedReader.readLine();
            String str = readLine == null ? "" : readLine;
            if (readLine == null) {
                bufferedReader.close();
                return arrayList;
            }
            arrayList.add(str);
        }
    }

    public final void a(String data, File file) {
        Intrinsics.d(data, "data");
        Intrinsics.d(file, "file");
        if (!file.exists()) {
            file.createNewFile();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        PrintWriter printWriter = new PrintWriter(fileOutputStream);
        printWriter.println(data);
        printWriter.close();
        fileOutputStream.flush();
        fileOutputStream.close();
    }

    public final void a(File file) {
        Intrinsics.d(file, "file");
        if (file.exists()) {
            file.delete();
        }
    }
}
