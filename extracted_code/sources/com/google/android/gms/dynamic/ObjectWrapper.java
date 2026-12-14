package com.google.android.gms.dynamic;

import A.B;
import Ub.c;
import Ub.j;
import ac.AbstractBinderC1140a;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class ObjectWrapper<T> extends AbstractBinderC1140a implements c {

    /* renamed from: b, reason: collision with root package name */
    public final Object f29304b;

    public ObjectWrapper(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", 1);
        this.f29304b = obj;
    }

    public static c G0(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        return queryLocalInterface instanceof c ? (c) queryLocalInterface : new j(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", 0);
    }

    public static <T> T unwrap(c cVar) {
        if (cVar instanceof ObjectWrapper) {
            return (T) ((ObjectWrapper) cVar).f29304b;
        }
        IBinder asBinder = cVar.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i10 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i10++;
                field = field2;
            }
        }
        if (i10 != 1) {
            int length = declaredFields.length;
            throw new IllegalArgumentException(B.j(length, "Unexpected number of IObjectWrapper declared fields: ", new StringBuilder(String.valueOf(length).length() + 53)));
        }
        Preconditions.checkNotNull(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return (T) field.get(asBinder);
        } catch (IllegalAccessException e10) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e10);
        } catch (NullPointerException e11) {
            throw new IllegalArgumentException("Binder object is null.", e11);
        }
    }

    public static <T> c wrap(T t9) {
        return new ObjectWrapper(t9);
    }
}
