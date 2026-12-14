package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.ContentResolver;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/content/ContentResolver;", "b", "()Landroid/content/ContentResolver;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class L extends Lambda implements Function0<ContentResolver> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27234d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27235e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f27236c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(Context context) {
        super(0);
        this.f27236c = context;
    }

    public final ContentResolver b() {
        int i10 = f27235e;
        int i11 = (i10 & 97) + (i10 | 97);
        f27234d = i11 % 128;
        int i12 = i11 % 2;
        ContentResolver contentResolver = this.f27236c.getContentResolver();
        Intrinsics.checkNotNull(contentResolver);
        if (i12 != 0) {
            throw null;
        }
        int i13 = f27234d;
        f27235e = ((i13 ^ 35) + ((i13 & 35) << 1)) % 128;
        return contentResolver;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ ContentResolver invoke() {
        f27235e = (f27234d + 49) % 128;
        ContentResolver b7 = b();
        int i10 = f27234d;
        int i11 = (i10 ^ 97) + ((i10 & 97) << 1);
        f27235e = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 72 / 0;
        }
        return b7;
    }
}
