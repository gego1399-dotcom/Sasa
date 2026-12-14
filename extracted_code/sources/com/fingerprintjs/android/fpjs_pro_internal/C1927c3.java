package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.ContentResolver;
import android.provider.Settings;
import com.google.android.gms.location.LocationRequest;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.c3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1927c3 extends Lambda implements Function0<Integer> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27985d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27986e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static int f27987f = 0;

    /* renamed from: g, reason: collision with root package name */
    public static int f27988g = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ sB6055 f27989c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1927c3(sB6055 sb6055) {
        super(0);
        this.f27989c = sb6055;
    }

    public static int vD14832N6715() {
        int i10 = f27985d;
        int i11 = i10 % 9064616;
        f27985d = i10 + 1;
        if (i11 != 0) {
            return f27986e;
        }
        int i12 = (int) Runtime.getRuntime().totalMemory();
        f27986e = i12;
        return i12;
    }

    public final Integer b() {
        int i10 = f27987f;
        f27988g = ((i10 ^ 41) + ((i10 & 41) << 1)) % 128;
        int i11 = sB6055.f28422c + 39;
        int i12 = i11 % 128;
        sB6055.f28423d = i12;
        int i13 = i11 % 2;
        sB6055 sb6055 = this.f27989c;
        if (i13 == 0) {
            ContentResolver contentResolver = sb6055.f28427a;
            throw null;
        }
        ContentResolver contentResolver2 = sb6055.f28427a;
        int i14 = i12 + 33;
        sB6055.f28422c = i14 % 128;
        if (i14 % 2 != 0) {
            throw null;
        }
        Intrinsics.checkNotNull(contentResolver2);
        Integer valueOf = Integer.valueOf(Settings.Global.getInt(contentResolver2, "auto_time_zone"));
        int i15 = f27988g + 79;
        f27987f = i15 % 128;
        if (i15 % 2 == 0) {
            return valueOf;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Integer invoke() {
        int i10 = f27987f;
        f27988g = ((i10 ^ LocationRequest.PRIORITY_NO_POWER) + ((i10 & LocationRequest.PRIORITY_NO_POWER) << 1)) % 128;
        Integer b7 = b();
        int i11 = f27988g;
        int i12 = (i11 & 99) + (i11 | 99);
        f27987f = i12 % 128;
        if (i12 % 2 == 0) {
            return b7;
        }
        throw null;
    }
}
