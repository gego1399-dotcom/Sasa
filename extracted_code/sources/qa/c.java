package Qa;

import A2.k;
import Na.M;
import P4.y;
import Qj.f;
import androidx.room.I;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x;
import org.json.JSONArray;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f12808a = new AtomicBoolean(false);

    public static final void a() {
        File[] listFiles;
        if (y.j0()) {
            return;
        }
        File z5 = k.z();
        if (z5 == null) {
            listFiles = new File[0];
        } else {
            listFiles = z5.listFiles(new M(4));
            if (listFiles == null) {
                listFiles = new File[0];
            }
        }
        ArrayList arrayList = new ArrayList(listFiles.length);
        for (File file : listFiles) {
            arrayList.add(AbstractC2205j0.z(file));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((Pa.c) next).c()) {
                arrayList2.add(next);
            }
        }
        List w02 = CollectionsKt.w0(arrayList2, new O1.b(2));
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = I.U1(0, Math.min(w02.size(), 5)).iterator();
        while (((f) it2).f12962c) {
            jSONArray.put(w02.get(((x) it2).nextInt()));
        }
        k.U("anr_reports", jSONArray, new b(0, w02));
    }
}
