package Vl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class w extends p {
    @Override // Vl.p
    public final I a(A file) {
        Intrinsics.d(file, "file");
        File file2 = file.toFile();
        Logger logger = y.f17196a;
        return new C1013d(1, new FileOutputStream(file2, true), new M());
    }

    @Override // Vl.p
    public void b(A source, A target) {
        Intrinsics.d(source, "source");
        Intrinsics.d(target, "target");
        if (source.toFile().renameTo(target.toFile())) {
            return;
        }
        throw new IOException("failed to move " + source + " to " + target);
    }

    @Override // Vl.p
    public final void c(A dir) {
        Intrinsics.d(dir, "dir");
        if (dir.toFile().mkdir()) {
            return;
        }
        o i10 = i(dir);
        if (i10 == null || !i10.f17172c) {
            throw new IOException("failed to create directory: " + dir);
        }
    }

    @Override // Vl.p
    public final void d(A path) {
        Intrinsics.d(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = path.toFile();
        if (file.delete() || !file.exists()) {
            return;
        }
        throw new IOException("failed to delete " + path);
    }

    @Override // Vl.p
    public final List g(A a2) {
        File file = a2.toFile();
        String[] list = file.list();
        if (list == null) {
            if (file.exists()) {
                throw new IOException("failed to list " + a2);
            }
            throw new FileNotFoundException("no such file: " + a2);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            Intrinsics.checkNotNull(str);
            arrayList.add(a2.d(str));
        }
        kotlin.collections.p.m(arrayList);
        Intrinsics.checkNotNull(arrayList);
        return arrayList;
    }

    @Override // Vl.p
    public o i(A path) {
        Intrinsics.d(path, "path");
        File file = path.toFile();
        boolean isFile = file.isFile();
        boolean isDirectory = file.isDirectory();
        long lastModified = file.lastModified();
        long length = file.length();
        if (!isFile && !isDirectory && lastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new o(isFile, isDirectory, null, Long.valueOf(length), null, Long.valueOf(lastModified), null);
    }

    @Override // Vl.p
    public final v j(A a2) {
        return new v(new RandomAccessFile(a2.toFile(), "r"));
    }

    @Override // Vl.p
    public final I k(A file) {
        Intrinsics.d(file, "file");
        File file2 = file.toFile();
        Logger logger = y.f17196a;
        return new C1013d(1, new FileOutputStream(file2, false), new M());
    }

    @Override // Vl.p
    public final K l(A file) {
        Intrinsics.d(file, "file");
        File file2 = file.toFile();
        Logger logger = y.f17196a;
        return new C1014e(new FileInputStream(file2), M.f17128d);
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
