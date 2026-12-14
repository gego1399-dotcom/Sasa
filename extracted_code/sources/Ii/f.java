package Ii;

import Fi.C0382g;
import Fi.y;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import x8.AbstractC5192a;

/* loaded from: classes4.dex */
public final class f extends c {

    /* renamed from: a, reason: collision with root package name */
    public final String f8126a;

    /* renamed from: b, reason: collision with root package name */
    public final C0382g f8127b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f8128c;

    public f(String text, C0382g contentType) {
        Intrinsics.d(text, "text");
        Intrinsics.d(contentType, "contentType");
        this.f8126a = text;
        this.f8127b = contentType;
        Charset j10 = im.c.j(contentType);
        this.f8128c = AbstractC5192a.N(text, j10 == null ? kotlin.text.a.f50919a : j10);
    }

    @Override // Ii.e
    public final Long a() {
        return Long.valueOf(this.f8128c.length);
    }

    @Override // Ii.e
    public final C0382g b() {
        return this.f8127b;
    }

    @Override // Ii.e
    public final y d() {
        return null;
    }

    @Override // Ii.c
    public final byte[] e() {
        return this.f8128c;
    }

    public final String toString() {
        return "TextContent[" + this.f8127b + "] \"" + StringsKt.d2(30, this.f8126a) + '\"';
    }
}
