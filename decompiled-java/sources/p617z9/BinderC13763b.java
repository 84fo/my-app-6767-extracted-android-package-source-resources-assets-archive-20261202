package p617z9;

import android.os.IBinder;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import p329o9.C9177s;

/* JADX INFO: renamed from: z9.b */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC13763b<T> extends InterfaceC13762a.a {

    /* JADX INFO: renamed from: a */
    public final Object f50174a;

    public BinderC13763b(Object obj) {
        this.f50174a = obj;
    }

    @NonNull
    /* JADX INFO: renamed from: t2 */
    public static <T> T m52295t2(@NonNull InterfaceC13762a interfaceC13762a) {
        if (interfaceC13762a instanceof BinderC13763b) {
            return (T) ((BinderC13763b) interfaceC13762a).f50174a;
        }
        IBinder iBinderAsBinder = interfaceC13762a.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i10 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i10++;
                field = field2;
            }
        }
        if (i10 != 1) {
            int length = declaredFields.length;
            StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 53);
            sb2.append("Unexpected number of IObjectWrapper declared fields: ");
            sb2.append(length);
            throw new IllegalArgumentException(sb2.toString());
        }
        C9177s.m37507l(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return (T) field.get(iBinderAsBinder);
        } catch (IllegalAccessException e10) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e10);
        } catch (NullPointerException e11) {
            throw new IllegalArgumentException("Binder object is null.", e11);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: u2 */
    public static <T> InterfaceC13762a m52296u2(@NonNull T t8) {
        return new BinderC13763b(t8);
    }
}
