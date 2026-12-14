package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.ContentResolver;
import android.provider.Settings;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class G1 extends Lambda implements Function0<String> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27154d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27155e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H1 f27156c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G1(H1 h12) {
        super(0);
        this.f27156c = h12;
    }

    public final String b() {
        f27155e = (f27154d + 17) % 128;
        int i10 = H1.f27169b;
        H1.f27170c = (i10 + 87) % 128;
        ContentResolver contentResolver = this.f27156c.f27171a;
        int i11 = (i10 ^ 5) + ((i10 & 5) << 1);
        H1.f27170c = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        Intrinsics.checkNotNull(contentResolver);
        String string = Settings.Secure.getString(contentResolver, "android_id");
        Intrinsics.checkNotNull(string);
        f27155e = (f27154d + 63) % 128;
        return string;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ String invoke() {
        int i10 = f27155e;
        f27154d = (((i10 | 107) << 1) - (i10 ^ 107)) % 128;
        String b7 = b();
        int i11 = f27155e;
        f27154d = ((i11 ^ 71) + ((i11 & 71) << 1)) % 128;
        return b7;
    }
}
