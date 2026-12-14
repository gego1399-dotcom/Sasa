package xi;

import Fi.C0382g;
import Fi.InterfaceC0391p;
import io.ktor.utils.io.InterfaceC3796t;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xi.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5215f extends Ii.d {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC3796t f57584a;

    /* renamed from: b, reason: collision with root package name */
    public final C0382g f57585b;

    /* renamed from: c, reason: collision with root package name */
    public final Long f57586c;

    /* renamed from: d, reason: collision with root package name */
    public final Fi.y f57587d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC0391p f57588e;

    public C5215f(Ii.e originalContent, InterfaceC3796t channel) {
        Intrinsics.d(originalContent, "originalContent");
        Intrinsics.d(channel, "channel");
        this.f57584a = channel;
        this.f57585b = originalContent.b();
        this.f57586c = originalContent.a();
        this.f57587d = originalContent.d();
        this.f57588e = originalContent.c();
    }

    @Override // Ii.e
    public final Long a() {
        return this.f57586c;
    }

    @Override // Ii.e
    public final C0382g b() {
        return this.f57585b;
    }

    @Override // Ii.e
    public final InterfaceC0391p c() {
        return this.f57588e;
    }

    @Override // Ii.e
    public final Fi.y d() {
        return this.f57587d;
    }

    @Override // Ii.d
    public final InterfaceC3796t e() {
        return this.f57584a;
    }
}
