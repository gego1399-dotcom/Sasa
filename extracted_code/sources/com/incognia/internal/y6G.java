package com.incognia.internal;

import androidx.room.I;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.Regex;

/* loaded from: classes4.dex */
public final class y6G implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final List f38661W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38662b;

    /* renamed from: f9, reason: collision with root package name */
    public final boolean f38663f9;

    public y6G(String str, List list, boolean z5) {
        this.f38662b = str;
        this.f38661W = list;
        this.f38663f9 = z5;
        new YUF(new Pc());
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f38662b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        List list;
        String str;
        int collectionSizeOrDefault;
        int i10;
        if (!this.f38663f9 || (list = this.f38661W) == null) {
            fm4.b8 = this.f38661W;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            MM mm2 = (MM) obj;
            if (mm2.f35901J != null && (str = mm2.PqK) != null && new Regex("^([0-9A-Fa-f]{1,2}[:-]){5}([0-9A-Fa-f]{1,2})$").c(str)) {
                char[] charArray = mm2.PqK.toCharArray();
                ArrayList arrayList2 = new ArrayList();
                for (char c2 : charArray) {
                    if (c2 != ':' && c2 != '-') {
                        arrayList2.add(Character.valueOf(c2));
                    }
                }
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10);
                ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault);
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj2 = arrayList2.get(i11);
                    i11++;
                    arrayList3.add(Integer.valueOf(Character.digit(((Character) obj2).charValue(), 16)));
                }
                int[] F02 = CollectionsKt.F0(arrayList3);
                if (ArraysKt.B(F02).size() < 3) {
                    continue;
                } else {
                    boolean z5 = true;
                    int[] iArr = new int[F02.length - 1];
                    Qj.g U12 = I.U1(1, F02.length);
                    int i12 = U12.f12957a;
                    int i13 = U12.f12958b;
                    int i14 = U12.f12959c;
                    if (i14 <= 0 ? i12 < i13 : i12 > i13) {
                        z5 = false;
                    }
                    if (!z5) {
                        i12 = i13;
                    }
                    while (z5) {
                        if (i12 != i13) {
                            i10 = i12 + i14;
                        } else {
                            if (!z5) {
                                throw new NoSuchElementException();
                            }
                            z5 = false;
                            i10 = i12;
                        }
                        int i15 = i12 - 1;
                        iArr[i15] = F02[i12] - F02[i15];
                        i12 = i10;
                    }
                    if (ArraysKt.B(iArr).size() >= 3 && (mm2.sVU || mm2.f35904b >= -89)) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        fm4.b8 = arrayList;
    }
}
