package com.fingerprintjs.android.fpjs_pro_internal;

import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()V"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class W0 extends Lambda implements Function0<Unit> {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ az f27823c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27824d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f27825e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W0(az azVar, String str, byte[] bArr) {
        super(0);
        this.f27823c = azVar;
        this.f27824d = str;
        this.f27825e = bArr;
    }

    public final void b() {
        az azVar = this.f27823c;
        String str = azVar.f27927a;
        Intrinsics.checkNotNull(str);
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(j0.f.i(azVar.f27927a, "/", this.f27824d));
        if (!file2.exists()) {
            file2.createNewFile();
        }
        FilesKt.f0(file2, this.f27825e);
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        b();
        return Unit.INSTANCE;
    }
}
