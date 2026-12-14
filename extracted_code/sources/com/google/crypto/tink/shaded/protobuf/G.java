package com.google.crypto.tink.shaded.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public static final G f32872a;

    /* renamed from: b, reason: collision with root package name */
    public static final G f32873b;

    /* renamed from: c, reason: collision with root package name */
    public static final G f32874c;

    /* renamed from: d, reason: collision with root package name */
    public static final G f32875d;

    /* renamed from: e, reason: collision with root package name */
    public static final G f32876e;

    /* renamed from: f, reason: collision with root package name */
    public static final G f32877f;

    /* renamed from: g, reason: collision with root package name */
    public static final G f32878g;

    /* renamed from: h, reason: collision with root package name */
    public static final G f32879h;

    /* renamed from: i, reason: collision with root package name */
    public static final G f32880i;

    /* renamed from: j, reason: collision with root package name */
    public static final G f32881j;

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ G[] f32882k;

    static {
        G g8 = new G("VOID", 0);
        f32872a = g8;
        G g9 = new G("INT", 1);
        f32873b = g9;
        G g10 = new G("LONG", 2);
        f32874c = g10;
        G g11 = new G("FLOAT", 3);
        f32875d = g11;
        G g12 = new G("DOUBLE", 4);
        f32876e = g12;
        G g13 = new G("BOOLEAN", 5);
        f32877f = g13;
        G g14 = new G("STRING", 6);
        f32878g = g14;
        C2613h c2613h = AbstractC2615j.f32940b;
        G g15 = new G("BYTE_STRING", 7);
        f32879h = g15;
        G g16 = new G("ENUM", 8);
        f32880i = g16;
        G g17 = new G("MESSAGE", 9);
        f32881j = g17;
        f32882k = new G[]{g8, g9, g10, g11, g12, g13, g14, g15, g16, g17};
    }

    public static G valueOf(String str) {
        return (G) Enum.valueOf(G.class, str);
    }

    public static G[] values() {
        return (G[]) f32882k.clone();
    }
}
