package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.ContentResolver;
import android.provider.Settings;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class U0 extends Lambda implements Function0<String> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27802d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27803e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ V0 f27804c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0(V0 v02) {
        super(0);
        this.f27804c = v02;
    }

    public final String b() {
        int i10 = f27802d;
        int i11 = ((i10 | 107) << 1) - (i10 ^ 107);
        f27803e = i11 % 128;
        int i12 = i11 % 2;
        V0 v02 = this.f27804c;
        if (i12 == 0) {
            int i13 = V0.f27814c;
            int i14 = (i13 & 3) + (i13 | 3);
            V0.f27813b = i14 % 128;
            int i15 = i14 % 2;
            ContentResolver contentResolver = v02.f27815a;
            if (i15 != 0) {
                throw null;
            }
            Intrinsics.checkNotNull(contentResolver);
            Intrinsics.checkNotNull(Settings.Global.getString(contentResolver, P28427.M5.f27436e.vD14832N6715()));
            throw null;
        }
        int i16 = V0.f27814c;
        int i17 = (i16 & 3) + (i16 | 3);
        V0.f27813b = i17 % 128;
        if (i17 % 2 != 0) {
            ContentResolver contentResolver2 = v02.f27815a;
            throw null;
        }
        ContentResolver contentResolver3 = v02.f27815a;
        Intrinsics.checkNotNull(contentResolver3);
        String string = Settings.Global.getString(contentResolver3, P28427.M5.f27436e.vD14832N6715());
        Intrinsics.checkNotNull(string);
        return string;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ String invoke() {
        int i10 = f27803e;
        f27802d = (((i10 | 43) << 1) - (i10 ^ 43)) % 128;
        String b7 = b();
        f27802d = (f27803e + 25) % 128;
        return b7;
    }
}
