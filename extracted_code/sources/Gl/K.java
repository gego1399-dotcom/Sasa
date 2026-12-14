package Gl;

import Vl.C1019j;
import Vl.InterfaceC1021l;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class K extends L {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5868b;

    /* renamed from: c, reason: collision with root package name */
    public final long f5869c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f5870d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC1021l f5871e;

    public /* synthetic */ K(Object obj, long j10, InterfaceC1021l interfaceC1021l, int i10) {
        this.f5868b = i10;
        this.f5870d = obj;
        this.f5869c = j10;
        this.f5871e = interfaceC1021l;
    }

    @Override // Gl.L
    public final long a() {
        switch (this.f5868b) {
        }
        return this.f5869c;
    }

    @Override // Gl.L
    public final w b() {
        int i10 = this.f5868b;
        Object obj = this.f5870d;
        switch (i10) {
            case 0:
                return (w) obj;
            default:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = w.f5991d;
                return androidx.room.I.s1(str);
        }
    }

    @Override // Gl.L
    public final InterfaceC1021l c() {
        switch (this.f5868b) {
            case 0:
                return (C1019j) this.f5871e;
            default:
                return (Vl.E) this.f5871e;
        }
    }
}
