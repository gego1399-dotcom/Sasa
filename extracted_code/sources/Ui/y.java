package ui;

import java.nio.charset.Charset;
import java.util.Comparator;
import kotlin.Pair;

/* loaded from: classes4.dex */
public final class y implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55946a;

    public /* synthetic */ y(int i10) {
        this.f55946a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f55946a) {
            case 0:
                return P4.y.D(com.bumptech.glide.c.x((Charset) obj), com.bumptech.glide.c.x((Charset) obj2));
            default:
                return P4.y.D((Float) ((Pair) obj2).getSecond(), (Float) ((Pair) obj).getSecond());
        }
    }
}
