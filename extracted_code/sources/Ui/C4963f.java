package ui;

import Fi.AbstractC0379d;
import Fi.C0382g;

/* renamed from: ui.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4963f extends Ii.c {

    /* renamed from: a, reason: collision with root package name */
    public final C0382g f55898a;

    /* renamed from: b, reason: collision with root package name */
    public final long f55899b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f55900c;

    public C4963f(C0382g c0382g, Object obj) {
        this.f55900c = obj;
        if (c0382g == null) {
            C0382g c0382g2 = AbstractC0379d.f5219a;
            c0382g = AbstractC0379d.f5220b;
        }
        this.f55898a = c0382g;
        this.f55899b = ((byte[]) obj).length;
    }

    @Override // Ii.e
    public final Long a() {
        return Long.valueOf(this.f55899b);
    }

    @Override // Ii.e
    public final C0382g b() {
        return this.f55898a;
    }

    @Override // Ii.c
    public final byte[] e() {
        return (byte[]) this.f55900c;
    }
}
