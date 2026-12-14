package Ea;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import za.e;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f4156b;

    /* renamed from: a, reason: collision with root package name */
    public static final b f4155a = new b();

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f4157c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f4158d = new HashSet();

    public static final void a(List events) {
        Intrinsics.d(events, "events");
        if (f4156b) {
            Iterator it = events.iterator();
            while (it.hasNext()) {
                if (f4158d.contains(((e) it.next()).f59092d)) {
                    it.remove();
                }
            }
        }
    }
}
