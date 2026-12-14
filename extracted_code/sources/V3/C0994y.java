package V3;

import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: V3.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0994y extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16740c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A f16741d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0994y(A a2, int i10) {
        super(0);
        this.f16740c = i10;
        this.f16741d = a2;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List list;
        switch (this.f16740c) {
            case 0:
                Pair pair = (Pair) this.f16741d.f16561h.getValue();
                return (pair == null || (list = (List) pair.getFirst()) == null) ? new ArrayList() : list;
            case 1:
                String str = this.f16741d.f16554a;
                if (Uri.parse(str).getFragment() == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                String fragment = Uri.parse(str).getFragment();
                StringBuilder sb2 = new StringBuilder();
                Intrinsics.checkNotNull(fragment);
                A.a(fragment, arrayList, sb2);
                String sb3 = sb2.toString();
                Intrinsics.c(sb3, "fragRegex.toString()");
                return new Pair(arrayList, sb3);
            case 2:
                String str2 = (String) this.f16741d.f16563j.getValue();
                if (str2 != null) {
                    return Pattern.compile(str2, 2);
                }
                return null;
            case 3:
                Pair pair2 = (Pair) this.f16741d.f16561h.getValue();
                if (pair2 != null) {
                    return (String) pair2.getSecond();
                }
                return null;
            case 4:
                String str3 = this.f16741d.f16554a;
                return Boolean.valueOf((str3 == null || Uri.parse(str3).getQuery() == null) ? false : true);
            case 5:
                return null;
            case 6:
                String str4 = this.f16741d.f16556c;
                if (str4 != null) {
                    return Pattern.compile(str4, 2);
                }
                return null;
            default:
                A a2 = this.f16741d;
                String str5 = a2.f16554a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (((Boolean) a2.f16558e.getValue()).booleanValue()) {
                    Uri parse = Uri.parse(str5);
                    for (String paramName : parse.getQueryParameterNames()) {
                        StringBuilder sb4 = new StringBuilder();
                        List<String> queryParameters = parse.getQueryParameters(paramName);
                        if (queryParameters.size() > 1) {
                            throw new IllegalArgumentException(A.B.o("Query parameter ", paramName, " must only be present once in ", str5, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                        }
                        String queryParam = (String) CollectionsKt.L(queryParameters);
                        if (queryParam == null) {
                            a2.f16560g = true;
                            queryParam = paramName;
                        }
                        Matcher matcher = A.f16549o.matcher(queryParam);
                        C0993x c0993x = new C0993x();
                        int i10 = 0;
                        while (matcher.find()) {
                            String group = matcher.group(1);
                            Intrinsics.b(group, "null cannot be cast to non-null type kotlin.String");
                            c0993x.f16739b.add(group);
                            Intrinsics.c(queryParam, "queryParam");
                            String substring = queryParam.substring(i10, matcher.start());
                            Intrinsics.c(substring, "substring(...)");
                            sb4.append(Pattern.quote(substring));
                            sb4.append("(.+?)?");
                            i10 = matcher.end();
                        }
                        if (i10 < queryParam.length()) {
                            String substring2 = queryParam.substring(i10);
                            Intrinsics.c(substring2, "substring(...)");
                            sb4.append(Pattern.quote(substring2));
                        }
                        String sb5 = sb4.toString();
                        Intrinsics.c(sb5, "argRegex.toString()");
                        c0993x.f16738a = kotlin.text.p.k1(sb5, A.f16551q, A.f16552r);
                        Intrinsics.c(paramName, "paramName");
                        linkedHashMap.put(paramName, c0993x);
                    }
                }
                return linkedHashMap;
        }
    }
}
