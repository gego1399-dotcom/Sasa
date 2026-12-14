package Bk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class F extends H {
    public F() {
        super("HTML", 1);
    }

    @Override // Bk.H
    public final String a(String string) {
        Intrinsics.d(string, "string");
        return kotlin.text.p.k1(kotlin.text.p.k1(string, "<", "&lt;"), ">", "&gt;");
    }
}
