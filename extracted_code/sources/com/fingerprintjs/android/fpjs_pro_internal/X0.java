package com.fingerprintjs.android.fpjs_pro_internal;

import java.io.File;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/N14263A23323;", "", "Ljava/io/FileNotFoundException;", "b", "()Lcom/fingerprintjs/android/fpjs_pro_internal/N14263A23323;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class X0 extends Lambda implements Function0<N14263A23323<? extends byte[], ? extends FileNotFoundException>> {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ az f27845c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27846d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X0(az azVar, String str) {
        super(0);
        this.f27845c = azVar;
        this.f27846d = str;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final N14263A23323<byte[], FileNotFoundException> invoke() {
        String str = this.f27845c.f27927a;
        Intrinsics.checkNotNull(str);
        File file = new File(j0.f.i(str, "/", this.f27846d));
        return !file.exists() ? new setTopP6481(new FileNotFoundException()) : new component8(FilesKt.c0(file));
    }
}
