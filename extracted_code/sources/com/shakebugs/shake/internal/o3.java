package com.shakebugs.shake.internal;

import com.shakebugs.shake.LogLevel;
import java.io.File;
import java.util.List;

/* loaded from: classes4.dex */
public class o3 {

    /* renamed from: a, reason: collision with root package name */
    private final File f40891a;

    /* renamed from: b, reason: collision with root package name */
    private final b4 f40892b;

    public o3(File file, b4 b4Var) {
        this.f40891a = file;
        this.f40892b = b4Var;
    }

    public void a(LogLevel logLevel, String str) {
        try {
            String str2 = C2762l1.a() + " " + logLevel.getLogLetter() + ":" + str;
            List b7 = this.f40892b.b(this.f40891a);
            b7.add(str2);
            long j10 = 0;
            for (int i10 = 0; i10 < b7.size(); i10++) {
                j10 += ((String) b7.get(i10)).getBytes().length;
            }
            while (j10 >= 524288) {
                long length = ((String) b7.get(0)).getBytes().length;
                b7.remove(0);
                j10 -= length;
            }
            this.f40892b.a(this.f40891a);
            this.f40892b.a(b7, this.f40891a);
        } catch (Exception unused) {
        }
    }
}
