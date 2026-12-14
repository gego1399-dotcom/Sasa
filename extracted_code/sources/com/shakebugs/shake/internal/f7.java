package com.shakebugs.shake.internal;

import java.io.File;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes4.dex */
public class f7 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final File f40518a;

    public f7(File file) {
        this.f40518a = file;
    }

    public File[] a(Comparator comparator) {
        File[] listFiles = this.f40518a.listFiles();
        if (comparator != null && listFiles != null && listFiles.length > 0) {
            Arrays.sort(listFiles, comparator);
        }
        return listFiles;
    }

    public String b() {
        return this.f40518a.getAbsolutePath() + "/video" + C2723b2.a() + ".mp4";
    }

    public void a() {
        C2723b2.a(this.f40518a, true);
    }
}
