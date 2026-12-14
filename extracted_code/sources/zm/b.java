package zm;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import rm.c;
import rm.e;
import rm.g;

/* loaded from: classes4.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f59245a = Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");

    public static c a(org.mp4parser.support.b bVar, String str) {
        List c2 = c(str, bVar, true);
        if (c2.isEmpty()) {
            return null;
        }
        return (c) c2.get(0);
    }

    public static c b(e eVar, String str) {
        List c2 = c(str, eVar, true);
        if (c2.isEmpty()) {
            return null;
        }
        return (c) c2.get(0);
    }

    public static List c(String str, Object obj, boolean z5) {
        String str2;
        if (str.startsWith("/")) {
            throw new RuntimeException("Cannot start at / - only relative path expression into the structure are allowed");
        }
        if (str.length() == 0) {
            if (obj instanceof g) {
                return Collections.singletonList((c) obj);
            }
            throw new RuntimeException("Result of path expression seems to be the root container. This is not allowed!");
        }
        int i10 = 0;
        if (str.contains("/")) {
            str2 = str.substring(str.indexOf(47) + 1);
            str = str.substring(0, str.indexOf(47));
        } else {
            str2 = "";
        }
        Matcher matcher = f59245a.matcher(str);
        if (!matcher.matches()) {
            throw new RuntimeException(String.valueOf(str).concat(" is invalid path."));
        }
        String group = matcher.group(1);
        if ("..".equals(group)) {
            throw new RuntimeException(".. notation no longer allowed");
        }
        if (!(obj instanceof e)) {
            return Collections.EMPTY_LIST;
        }
        int parseInt = matcher.group(2) != null ? Integer.parseInt(matcher.group(3)) : -1;
        LinkedList linkedList = new LinkedList();
        for (c cVar : ((e) obj).getBoxes()) {
            if (cVar.getType().matches(group)) {
                if (parseInt == -1 || parseInt == i10) {
                    linkedList.addAll(c(str2, cVar, z5));
                }
                i10++;
            }
            if (z5 || parseInt >= 0) {
                if (!linkedList.isEmpty()) {
                    break;
                }
            }
        }
        return linkedList;
    }
}
