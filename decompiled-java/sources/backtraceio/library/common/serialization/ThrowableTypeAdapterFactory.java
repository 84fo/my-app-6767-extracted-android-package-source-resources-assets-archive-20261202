package backtraceio.library.common.serialization;

import backtraceio.library.logger.BacktraceLogger;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p272lg.AbstractC7542a0;
import p272lg.AbstractC7554l;
import p272lg.C7548f;
import p272lg.C7557o;
import p272lg.C7558p;
import p272lg.InterfaceC7544b0;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;
import tg.EnumC11376b;

/* JADX INFO: loaded from: classes.dex */
public class ThrowableTypeAdapterFactory implements InterfaceC7544b0 {
    private final transient String LOG_TAG = ThrowableTypeAdapterFactory.class.getSimpleName();

    public static class ConstructorSpec<T extends Throwable> {
        final Object[] args;
        final Class<?>[] paramTypes;

        public ConstructorSpec(Class<?>[] clsArr, Object[] objArr) {
            this.paramTypes = clsArr;
            this.args = objArr;
        }
    }

    @Override // p272lg.InterfaceC7544b0
    public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
        final Class<? super T> clsM43302c = c10991a.m43302c();
        if (Throwable.class.isAssignableFrom(clsM43302c)) {
            final AbstractC7542a0<T> abstractC7542a0M31297l = c7548f.m31297l(AbstractC7554l.class);
            final AbstractC7542a0<T> abstractC7542a0M31297l2 = c7548f.m31297l(StackTraceElement.class);
            final AbstractC7542a0<T> abstractC7542a0M31297l3 = c7548f.m31297l(Throwable.class);
            return new AbstractC7542a0<T>() { // from class: backtraceio.library.common.serialization.ThrowableTypeAdapterFactory.1
                /* JADX WARN: Multi-variable type inference failed */
                private T createFallbackInstanceOrThrow(Throwable th2, String str, List<StackTraceElement> list) {
                    String str2 = String.format("Deserialized to %s but expected assignable to %s. Message: %s", th2 != null ? th2.getClass().getName() : "null", clsM43302c.getName(), str);
                    try {
                        Constructor<T> declaredConstructor = clsM43302c.getDeclaredConstructor(String.class, Throwable.class);
                        declaredConstructor.setAccessible(true);
                        T tNewInstance = declaredConstructor.newInstance(str2, th2);
                        ((Throwable) tNewInstance).setStackTrace((StackTraceElement[]) list.toArray(new StackTraceElement[0]));
                        return tNewInstance;
                    } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
                        throw new C7558p("Could not create fallback instance of " + clsM43302c.getName() + ": " + e10.getMessage(), e10);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                private Class<? extends Throwable> determineClassToInstantiate(String str) {
                    Class<? extends Throwable> cls = clsM43302c;
                    if (str != null) {
                        try {
                            Class cls2 = Class.forName(str);
                            if (Throwable.class.isAssignableFrom(cls2) && clsM43302c.isAssignableFrom(cls2)) {
                                return cls2;
                            }
                        } catch (ClassNotFoundException unused) {
                            BacktraceLogger.m6443d(ThrowableTypeAdapterFactory.this.LOG_TAG, "Class " + str + " not found, will fall back to using rawType (the type requested from Gson): " + clsM43302c.getSimpleName());
                        }
                    }
                    return cls;
                }

                /* JADX WARN: Incorrect return type in method signature: <T:Ljava/lang/Throwable;>(Ljava/lang/Class<TT;>;Ljava/lang/String;Ljava/lang/Throwable;)TT; */
                private Throwable tryInstantiateThrowable(Class cls, String str, Throwable th2) {
                    ConstructorSpec[] constructorSpecArr = {new ConstructorSpec(new Class[]{String.class, Throwable.class}, new Object[]{str, th2}), new ConstructorSpec(new Class[]{Throwable.class}, new Object[]{th2}), new ConstructorSpec(new Class[]{String.class}, new Object[]{str}), new ConstructorSpec(new Class[0], new Object[0])};
                    for (int i10 = 0; i10 < 4; i10++) {
                        ConstructorSpec constructorSpec = constructorSpecArr[i10];
                        try {
                            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(constructorSpec.paramTypes);
                            declaredConstructor.setAccessible(true);
                            Throwable th3 = (Throwable) declaredConstructor.newInstance(constructorSpec.args);
                            if (th2 != null) {
                                try {
                                    th3.initCause(th2);
                                } catch (Exception unused) {
                                    BacktraceLogger.m6443d(ThrowableTypeAdapterFactory.this.LOG_TAG, "Could not initCause for " + cls.getName() + " after constructor with args: " + Arrays.toString(constructorSpec.paramTypes));
                                }
                            }
                            return th3;
                        } catch (Exception e10) {
                            BacktraceLogger.m6443d(ThrowableTypeAdapterFactory.this.LOG_TAG, "Failed to instantiate " + cls.getName() + " with constructor with args: " + Arrays.toString(constructorSpec.paramTypes) + ", error message: " + e10);
                        }
                    }
                    return null;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r8v7, types: [T, java.lang.Object, java.lang.Throwable] */
                @Override // p272lg.AbstractC7542a0
                public T read(C11375a c11375a) throws IOException {
                    if (c11375a.mo38746Q() == EnumC11376b.NULL) {
                        c11375a.mo38744K();
                        return null;
                    }
                    AbstractC7554l abstractC7554l = (AbstractC7554l) abstractC7542a0M31297l.read(c11375a);
                    if (!abstractC7554l.m31352q()) {
                        throw new C7558p("Expected a JSON object for Throwable deserialization");
                    }
                    C7557o c7557oM31348g = abstractC7554l.m31348g();
                    String strMo31342l = c7557oM31348g.m31362H("class") ? c7557oM31348g.m31359E("class").mo31342l() : null;
                    String strMo31342l2 = (c7557oM31348g.m31362H("message") && c7557oM31348g.m31359E("message").m31353t()) ? c7557oM31348g.m31359E("message").mo31342l() : null;
                    List<StackTraceElement> arrayList = new ArrayList<>();
                    if (c7557oM31348g.m31362H("stack-trace") && c7557oM31348g.m31359E("stack-trace").m31350m()) {
                        Iterator<AbstractC7554l> it = c7557oM31348g.m31360F("stack-trace").iterator();
                        while (it.hasNext()) {
                            arrayList.add((StackTraceElement) abstractC7542a0M31297l2.fromJsonTree(it.next()));
                        }
                    }
                    Throwable th2 = (c7557oM31348g.m31362H("cause") && c7557oM31348g.m31359E("cause").m31352q()) ? (Throwable) abstractC7542a0M31297l3.fromJsonTree(c7557oM31348g.m31361G("cause")) : null;
                    Class<? extends Throwable> clsDetermineClassToInstantiate = determineClassToInstantiate(strMo31342l);
                    ?? r10 = (T) tryInstantiateThrowable(clsDetermineClassToInstantiate, strMo31342l2, th2);
                    if (r10 == 0) {
                        BacktraceLogger.m6446w(ThrowableTypeAdapterFactory.this.LOG_TAG, String.format("Could not instantiate specific Throwable type '%s'. Falling back by returning null.", clsDetermineClassToInstantiate.getName()));
                        return null;
                    }
                    r10.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                    return clsM43302c.isInstance(r10) ? r10 : createFallbackInstanceOrThrow(r10, strMo31342l2, arrayList);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // p272lg.AbstractC7542a0
                public void write(C11377c c11377c, T t8) throws IOException {
                    if (t8 == 0) {
                        c11377c.mo38775s();
                        return;
                    }
                    Throwable th2 = (Throwable) t8;
                    c11377c.mo38769e();
                    c11377c.mo38774p("message").mo38765Y(th2.getMessage());
                    c11377c.mo38774p("class").mo38765Y(th2.getClass().getName());
                    c11377c.mo38774p("stack-trace");
                    c11377c.mo38767d();
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        abstractC7542a0M31297l2.write(c11377c, stackTraceElement);
                    }
                    c11377c.mo38772g();
                    if (th2.getCause() != null) {
                        c11377c.mo38774p("cause");
                        abstractC7542a0M31297l3.write(c11377c, th2.getCause());
                    }
                    c11377c.mo38773h();
                }
            };
        }
        BacktraceLogger.m6443d(this.LOG_TAG, "ThrowableTypeAdapterFactory doesn't handle " + clsM43302c.getName() + " type");
        return null;
    }
}
