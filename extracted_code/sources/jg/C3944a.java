package jg;

import Sh.r;
import android.app.Activity;
import ig.C3763a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: jg.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3944a implements r {

    /* renamed from: a, reason: collision with root package name */
    public C3763a f50067a;

    /* renamed from: b, reason: collision with root package name */
    public Activity f50068b;

    @Override // Sh.r
    public final boolean a(int i10, String[] permissions, int[] grantResults) {
        C3763a c3763a;
        Intrinsics.d(permissions, "permissions");
        Intrinsics.d(grantResults, "grantResults");
        boolean z5 = false;
        if (i10 != 1001 || (c3763a = this.f50067a) == null) {
            return false;
        }
        if (grantResults.length != 0 && grantResults[0] == 0) {
            z5 = true;
        }
        Intrinsics.checkNotNull(c3763a);
        c3763a.a(z5);
        this.f50067a = null;
        return true;
    }
}
