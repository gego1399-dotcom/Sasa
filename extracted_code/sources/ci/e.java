package Ci;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.nio.charset.CharsetDecoder;
import kotlin.jvm.internal.j;

/* loaded from: classes4.dex */
public final class e extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public CharsetDecoder f2752j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f2753k;

    /* renamed from: l, reason: collision with root package name */
    public int f2754l;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f2753k = obj;
        this.f2754l |= LinearLayoutManager.INVALID_OFFSET;
        return j.o(null, null, this);
    }
}
