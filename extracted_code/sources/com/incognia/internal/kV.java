package com.incognia.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class kV extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Pwm f37556W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ XnD f37557b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kV(XnD xnD, Pwm pwm) {
        super(1);
        this.f37557b = xnD;
        this.f37556W = pwm;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        yL2 yl2 = yL2.f38684b;
        XnD xnD = this.f37557b;
        ContentValues contentValues = new ContentValues();
        try {
            String str = yL2.f38685f9;
            String str2 = vkA.f38371b;
            contentValues.put(str, ICR.W(vkA.b(xnD.sVU).toString()));
            contentValues.put(yL2.gmP, xnD.f36744W);
            contentValues.put(yL2.sVU, Long.valueOf(xnD.f36746f9));
        } catch (Throwable unused) {
        }
        this.f37556W.b(sQLiteDatabase, contentValues);
        return Unit.INSTANCE;
    }
}
