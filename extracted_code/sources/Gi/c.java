package Gi;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f5746a;

    public final int a(int i10) {
        return ((int[]) this.f5746a.get(i10 / 768))[i10 % 768];
    }

    public final void b(int i10, int i11) {
        ((int[]) this.f5746a.get(i10 / 768))[i10 % 768] = i11;
    }
}
