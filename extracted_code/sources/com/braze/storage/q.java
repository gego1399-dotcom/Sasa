package com.braze.storage;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.braze.storage.DataStoreProvider;
import dl.G;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q extends Cj.c {

    /* renamed from: a, reason: collision with root package name */
    public DataStoreProvider.Companion f25250a;

    /* renamed from: b, reason: collision with root package name */
    public Iterator f25251b;

    /* renamed from: c, reason: collision with root package name */
    public G f25252c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f25253d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DataStoreProvider.Companion f25254e;

    /* renamed from: f, reason: collision with root package name */
    public int f25255f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(DataStoreProvider.Companion companion, Continuation continuation) {
        super(continuation);
        this.f25254e = companion;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f25253d = obj;
        this.f25255f |= LinearLayoutManager.INVALID_OFFSET;
        return this.f25254e.shutdownAllDataStores(this);
    }
}
