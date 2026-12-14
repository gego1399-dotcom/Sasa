package kotlinx.serialization.descriptors;

import P4.y;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes.dex */
public interface SerialDescriptor {
    default boolean b() {
        return false;
    }

    int c(String str);

    int d();

    String e(int i10);

    List f(int i10);

    SerialDescriptor g(int i10);

    default List getAnnotations() {
        return CollectionsKt.emptyList();
    }

    String h();

    boolean i(int i10);

    default boolean isInline() {
        return false;
    }

    y l();
}
