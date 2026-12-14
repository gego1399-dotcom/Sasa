package Sh;

import Em.X;
import android.util.Log;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public final class a implements e {

    /* renamed from: a, reason: collision with root package name */
    public final c f15092a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X f15093b;

    public a(X x10, c cVar) {
        this.f15093b = x10;
        this.f15092a = cVar;
    }

    @Override // Sh.e
    public final void a(ByteBuffer byteBuffer) {
        X x10 = this.f15093b;
        try {
            this.f15092a.k(((n) x10.f4420d).decodeMessage(byteBuffer));
        } catch (RuntimeException e10) {
            Log.e("BasicMessageChannel#" + ((String) x10.f4419c), "Failed to handle message reply", e10);
        }
    }
}
