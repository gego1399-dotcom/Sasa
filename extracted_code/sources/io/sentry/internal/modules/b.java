package io.sentry.internal.modules;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import za.i;

/* loaded from: classes4.dex */
public final class b extends c {

    /* renamed from: e, reason: collision with root package name */
    public final Pattern f49162e;

    /* renamed from: f, reason: collision with root package name */
    public final Pattern f49163f;

    /* renamed from: g, reason: collision with root package name */
    public final ClassLoader f49164g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ILogger iLogger) {
        super(iLogger);
        ClassLoader classLoader = b.class.getClassLoader();
        this.f49162e = Pattern.compile(".*/(.+)!/META-INF/MANIFEST.MF");
        this.f49163f = Pattern.compile("(.*?)-(\\d+\\.\\d+.*).jar");
        this.f49164g = i.j(classLoader);
    }

    @Override // io.sentry.internal.modules.c
    public final Map b() {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<URL> resources = this.f49164g.getResources("META-INF/MANIFEST.MF");
            while (resources.hasMoreElements()) {
                Matcher matcher = this.f49162e.matcher(resources.nextElement().toString());
                a aVar = null;
                String group = (matcher.matches() && matcher.groupCount() == 1) ? matcher.group(1) : null;
                if (group != null) {
                    Matcher matcher2 = this.f49163f.matcher(group);
                    if (matcher2.matches() && matcher2.groupCount() == 2) {
                        aVar = new a(matcher2.group(1), matcher2.group(2));
                    }
                }
                if (aVar != null) {
                    arrayList.add(aVar);
                }
            }
        } catch (Throwable th2) {
            this.f49166a.j(SentryLevel.ERROR, "Unable to detect modules via manifest files.", th2);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar2 = (a) it.next();
            hashMap.put(aVar2.f49160a, aVar2.f49161b);
        }
        return hashMap;
    }
}
