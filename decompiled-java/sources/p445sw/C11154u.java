package p445sw;

import android.annotation.TargetApi;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: renamed from: sw.u */
/* JADX INFO: loaded from: classes2.dex */
public class C11154u {

    /* JADX INFO: renamed from: sw.u$a */
    @TargetApi(24)
    @IgnoreJRERequirement
    public static final class a extends C11154u {
        @Override // p445sw.C11154u
        /* JADX INFO: renamed from: b */
        public Object mo43892b(Method method, Class<?> cls, Object obj, Object[] objArr) {
            return C11145l.m43855a(method, cls, obj, objArr);
        }

        @Override // p445sw.C11154u
        /* JADX INFO: renamed from: c */
        public boolean mo43893c(Method method) {
            return method.isDefault();
        }
    }

    /* JADX INFO: renamed from: sw.u$b */
    @IgnoreJRERequirement
    public static class b extends C11154u {
        @Override // p445sw.C11154u
        /* JADX INFO: renamed from: a */
        public String mo43891a(Method method, int i10) {
            Parameter parameter = method.getParameters()[i10];
            if (!parameter.isNamePresent()) {
                return super.mo43891a(method, i10);
            }
            return "parameter '" + parameter.getName() + '\'';
        }

        @Override // p445sw.C11154u
        /* JADX INFO: renamed from: b */
        public Object mo43892b(Method method, Class<?> cls, Object obj, Object[] objArr) {
            return C11145l.m43855a(method, cls, obj, objArr);
        }

        @Override // p445sw.C11154u
        /* JADX INFO: renamed from: c */
        public boolean mo43893c(Method method) {
            return method.isDefault();
        }
    }

    /* JADX INFO: renamed from: a */
    public String mo43891a(Method method, int i10) {
        return "parameter #" + (i10 + 1);
    }

    /* JADX INFO: renamed from: b */
    public Object mo43892b(Method method, Class<?> cls, Object obj, Object[] objArr) {
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: c */
    public boolean mo43893c(Method method) {
        return false;
    }
}
