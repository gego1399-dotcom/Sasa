package com.huawei.hms.maps.utils;

import android.content.Context;
import android.graphics.Bitmap;

/* loaded from: classes4.dex */
public abstract class maa {

    /* renamed from: a, reason: collision with root package name */
    private volatile Bitmap f34764a;

    public abstract Bitmap a(Context context);

    public Bitmap b(Context context) {
        if (this.f34764a == null) {
            synchronized (this) {
                try {
                    if (this.f34764a == null) {
                        this.f34764a = a(context);
                    }
                } finally {
                }
            }
        }
        return this.f34764a;
    }
}
