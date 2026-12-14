package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetManager;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: classes3.dex */
public abstract class b implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25520a;

    /* renamed from: b, reason: collision with root package name */
    public Object f25521b;

    /* renamed from: c, reason: collision with root package name */
    public final Comparable f25522c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f25523d;

    public /* synthetic */ b(int i10, Comparable comparable, Object obj) {
        this.f25520a = i10;
        this.f25523d = obj;
        this.f25522c = comparable;
    }

    private final void c() {
    }

    private final void f() {
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        switch (this.f25520a) {
            case 0:
                Object obj = this.f25521b;
                if (obj != null) {
                    try {
                        g(obj);
                        break;
                    } catch (IOException unused) {
                        return;
                    }
                }
                break;
            default:
                Object obj2 = this.f25521b;
                if (obj2 != null) {
                    try {
                        g(obj2);
                        break;
                    } catch (IOException unused2) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i10 = this.f25520a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final int d() {
        switch (this.f25520a) {
        }
        return 1;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(com.bumptech.glide.f fVar, d dVar) {
        switch (this.f25520a) {
            case 0:
                try {
                    Object i10 = i((AssetManager) this.f25523d, (String) this.f25522c);
                    this.f25521b = i10;
                    dVar.f(i10);
                    break;
                } catch (IOException e10) {
                    Log.isLoggable("AssetPathFetcher", 3);
                    dVar.c(e10);
                }
            default:
                try {
                    Object h6 = h((ContentResolver) this.f25523d, (Uri) this.f25522c);
                    this.f25521b = h6;
                    dVar.f(h6);
                    break;
                } catch (FileNotFoundException e11) {
                    Log.isLoggable("LocalUriFetcher", 3);
                    dVar.c(e11);
                    return;
                }
        }
    }

    public abstract void g(Object obj);

    public abstract Object h(ContentResolver contentResolver, Uri uri);

    public abstract Object i(AssetManager assetManager, String str);
}
