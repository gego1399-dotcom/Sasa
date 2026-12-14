package com.shakebugs.shake.internal;

import java.io.File;
import java.util.Comparator;

/* renamed from: com.shakebugs.shake.internal.a2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C2719a2 implements Comparator {
    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(File file, File file2) {
        return file.getName().compareTo(file2.getName());
    }
}
