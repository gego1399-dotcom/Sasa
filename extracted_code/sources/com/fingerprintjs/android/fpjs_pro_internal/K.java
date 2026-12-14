package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.ContentResolver;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/content/ContentResolver;", "b", "()Landroid/content/ContentResolver;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class K extends Lambda implements Function0<ContentResolver> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27219d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27220e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f27221c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(Context context) {
        super(0);
        this.f27221c = context;
    }

    public final ContentResolver b() {
        int i10 = f27220e;
        f27219d = ((i10 ^ 49) + ((i10 & 49) << 1)) % 128;
        ContentResolver contentResolver = this.f27221c.getContentResolver();
        Intrinsics.checkNotNull(contentResolver);
        int i11 = f27219d;
        int i12 = (i11 ^ 53) + ((i11 & 53) << 1);
        f27220e = i12 % 128;
        if (i12 % 2 != 0) {
            return contentResolver;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ ContentResolver invoke() {
        int i10 = f27220e;
        f27219d = ((i10 & 87) + (i10 | 87)) % 128;
        ContentResolver b7 = b();
        f27219d = (f27220e + 21) % 128;
        return b7;
    }
}
