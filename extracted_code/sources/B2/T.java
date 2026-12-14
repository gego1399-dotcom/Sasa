package b2;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.io.FileOutputStream;

/* loaded from: classes.dex */
public final class T extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public FileOutputStream f22690j;

    /* renamed from: k, reason: collision with root package name */
    public long f22691k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f22692l;
    public int m;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22692l = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return m0.a(null, this);
    }
}
