package gu;

import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Field;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gu.g */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lgu/a;", "Ljava/lang/StackTraceElement;", "c", "(Lgu/a;)Ljava/lang/StackTraceElement;", "Lgu/f;", "a", "(Lgu/a;)Lgu/f;", BuildConfig.FLAVOR, "b", "(Lgu/a;)I", "kotlin-stdlib"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6010g {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC6009f m26370a(AbstractC6004a abstractC6004a) {
        return (InterfaceC6009f) abstractC6004a.getClass().getAnnotation(InterfaceC6009f.class);
    }

    /* JADX INFO: renamed from: b */
    public static final int m26371b(AbstractC6004a abstractC6004a) {
        try {
            Field declaredField = abstractC6004a.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(abstractC6004a);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final StackTraceElement m26372c(@NotNull AbstractC6004a abstractC6004a) {
        String strM26365c;
        Intrinsics.checkNotNullParameter(abstractC6004a, "<this>");
        InterfaceC6009f interfaceC6009fM26370a = m26370a(abstractC6004a);
        if (interfaceC6009fM26370a == null || interfaceC6009fM26370a.m26369v() < 1) {
            return null;
        }
        int iM26371b = m26371b(abstractC6004a);
        int i10 = iM26371b < 0 ? -1 : interfaceC6009fM26370a.m26367l()[iM26371b];
        String strM26377b = C6012i.f23266a.m26377b(abstractC6004a);
        if (strM26377b == null) {
            strM26365c = interfaceC6009fM26370a.m26365c();
        } else {
            strM26365c = strM26377b + '/' + interfaceC6009fM26370a.m26365c();
        }
        return new StackTraceElement(strM26365c, interfaceC6009fM26370a.m26368m(), interfaceC6009fM26370a.m26366f(), i10);
    }
}
