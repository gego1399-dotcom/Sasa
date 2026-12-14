package xi;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.nio.charset.Charset;

/* loaded from: classes4.dex */
public final class x extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public StringBuilder f57649j;

    /* renamed from: k, reason: collision with root package name */
    public Charset f57650k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f57651l;
    public int m;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f57651l = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return q1.w.a(null, null, null, this);
    }
}
