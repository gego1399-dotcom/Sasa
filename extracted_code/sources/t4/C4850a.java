package t4;

import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;
import r4.InterfaceC4695a;

/* renamed from: t4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4850a implements InterfaceC4643a {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4695a f55100a;

    public C4850a(InterfaceC4695a db2) {
        Intrinsics.d(db2, "db");
        this.f55100a = db2;
    }

    @Override // q4.InterfaceC4643a
    public final boolean G() {
        return this.f55100a.G();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f55100a.close();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00c7, code lost:
    
        if (r3.equals("END") == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00d3, code lost:
    
        r5 = t4.EnumC4852c.f55102a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00d0, code lost:
    
        if (r3.equals("COM") == false) goto L51;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // q4.InterfaceC4643a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final q4.InterfaceC4645c p2(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t4.C4850a.p2(java.lang.String):q4.c");
    }
}
