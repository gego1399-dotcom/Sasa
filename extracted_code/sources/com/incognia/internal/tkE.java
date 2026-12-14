package com.incognia.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class tkE extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ AK f38216W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f38217b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tkE(ArrayList arrayList, AK ak2) {
        super(1);
        this.f38217b = arrayList;
        this.f38216W = ak2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ArrayList arrayList = this.f38217b;
        AK ak2 = this.f38216W;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            xK xKVar = (xK) obj2;
            hJ hJVar = hJ.f37327b;
            ContentValues contentValues = new ContentValues();
            try {
                contentValues.put(hJ.f37328f9, ICR.W(xKVar.sVU.W().toString()));
                contentValues.put(hJ.gmP, xKVar.f38615W);
                contentValues.put(hJ.sVU, Long.valueOf(xKVar.f38617f9));
            } catch (Throwable unused) {
            }
            ak2.b(sQLiteDatabase, contentValues);
        }
        return Unit.INSTANCE;
    }
}
