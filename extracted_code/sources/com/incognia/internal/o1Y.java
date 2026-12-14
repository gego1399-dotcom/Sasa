package com.incognia.internal;

import android.content.Context;
import java.io.File;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class o1Y {

    /* renamed from: b, reason: collision with root package name */
    public final Context f37778b;

    /* renamed from: W, reason: collision with root package name */
    public static final String f37776W = (String) wGk.oP.getValue();

    /* renamed from: f9, reason: collision with root package name */
    public static final String f37777f9 = (String) wGk.eym.getValue();
    public static final String sVU = (String) wGk.lqg.getValue();
    public static final String gmP = (String) wGk.f38524la.getValue();

    /* renamed from: J, reason: collision with root package name */
    public static final String f37774J = (String) wGk.Mu.getValue();
    public static final String PqK = (String) wGk.cF.getValue();

    /* renamed from: V, reason: collision with root package name */
    public static final String f37775V = (String) wGk.In.getValue();

    public o1Y(Context context) {
        this.f37778b = context;
    }

    public final void b(long j10) {
        try {
            File b7 = b(odR.f37817W);
            if (b7 == null) {
                return;
            }
            FilesKt.g0(new File(b7, f37776W), String.valueOf(j10));
        } catch (Throwable unused) {
        }
    }

    public final File b(bdh bdhVar) {
        File noBackupFilesDir;
        String str;
        if (!CnH.b(CnH.f35271b, 21, 0, 2) || (noBackupFilesDir = this.f37778b.getNoBackupFilesDir()) == null) {
            return null;
        }
        if (Intrinsics.areEqual(bdhVar, GmL.f35597W)) {
            str = PqK;
        } else if (Intrinsics.areEqual(bdhVar, Q7W.f36279W)) {
            str = f37774J;
        } else {
            if (!Intrinsics.areEqual(bdhVar, odR.f37817W)) {
                throw new NoWhenBranchMatchedException();
            }
            str = f37775V;
        }
        File file = new File(noBackupFilesDir, str);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public final bdh b() {
        return new d9U(new vQ(this.f37778b, sVU), new vQ(this.f37778b, gmP), new vQ(this.f37778b, f37777f9)).b();
    }
}
