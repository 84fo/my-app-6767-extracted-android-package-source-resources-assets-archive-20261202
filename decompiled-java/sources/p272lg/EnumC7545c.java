package p272lg;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: lg.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EnumC7545c implements InterfaceC7546d {

    /* JADX INFO: renamed from: a */
    public static final EnumC7545c f28790a = new a("IDENTITY", 0);

    /* JADX INFO: renamed from: b */
    public static final EnumC7545c f28791b = new EnumC7545c("UPPER_CAMEL_CASE", 1) { // from class: lg.c.b
        {
            a aVar = null;
        }

        @Override // p272lg.InterfaceC7546d
        /* JADX INFO: renamed from: b */
        public String mo31280b(Field field) {
            return EnumC7545c.m31279e(field.getName());
        }
    };

    /* JADX INFO: renamed from: c */
    public static final EnumC7545c f28792c = new EnumC7545c("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: lg.c.c
        {
            a aVar = null;
        }

        @Override // p272lg.InterfaceC7546d
        /* JADX INFO: renamed from: b */
        public String mo31280b(Field field) {
            return EnumC7545c.m31279e(EnumC7545c.m31278d(field.getName(), ' '));
        }
    };

    /* JADX INFO: renamed from: d */
    public static final EnumC7545c f28793d = new EnumC7545c("UPPER_CASE_WITH_UNDERSCORES", 3) { // from class: lg.c.d
        {
            a aVar = null;
        }

        @Override // p272lg.InterfaceC7546d
        /* JADX INFO: renamed from: b */
        public String mo31280b(Field field) {
            return EnumC7545c.m31278d(field.getName(), '_').toUpperCase(Locale.ENGLISH);
        }
    };

    /* JADX INFO: renamed from: e */
    public static final EnumC7545c f28794e = new EnumC7545c("LOWER_CASE_WITH_UNDERSCORES", 4) { // from class: lg.c.e
        {
            a aVar = null;
        }

        @Override // p272lg.InterfaceC7546d
        /* JADX INFO: renamed from: b */
        public String mo31280b(Field field) {
            return EnumC7545c.m31278d(field.getName(), '_').toLowerCase(Locale.ENGLISH);
        }
    };

    /* JADX INFO: renamed from: f */
    public static final EnumC7545c f28795f = new EnumC7545c("LOWER_CASE_WITH_DASHES", 5) { // from class: lg.c.f
        {
            a aVar = null;
        }

        @Override // p272lg.InterfaceC7546d
        /* JADX INFO: renamed from: b */
        public String mo31280b(Field field) {
            return EnumC7545c.m31278d(field.getName(), '-').toLowerCase(Locale.ENGLISH);
        }
    };

    /* JADX INFO: renamed from: g */
    public static final EnumC7545c f28796g = new EnumC7545c("LOWER_CASE_WITH_DOTS", 6) { // from class: lg.c.g
        {
            a aVar = null;
        }

        @Override // p272lg.InterfaceC7546d
        /* JADX INFO: renamed from: b */
        public String mo31280b(Field field) {
            return EnumC7545c.m31278d(field.getName(), '.').toLowerCase(Locale.ENGLISH);
        }
    };

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ EnumC7545c[] f28797h = m31277c();

    /* JADX INFO: renamed from: lg.c$a */
    public final enum a extends EnumC7545c {
        public a(String str, int i10) {
            super(str, i10, null);
        }

        @Override // p272lg.InterfaceC7546d
        /* JADX INFO: renamed from: b */
        public String mo31280b(Field field) {
            return field.getName();
        }
    }

    public EnumC7545c(String str, int i10) {
        super(str, i10);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ EnumC7545c[] m31277c() {
        return new EnumC7545c[]{f28790a, f28791b, f28792c, f28793d, f28794e, f28795f, f28796g};
    }

    /* JADX INFO: renamed from: d */
    public static String m31278d(String str, char c10) {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isUpperCase(cCharAt) && sb2.length() != 0) {
                sb2.append(c10);
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: e */
    public static String m31279e(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    break;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i10 == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i10) + upperCase + str.substring(i10 + 1);
            }
        }
        return str;
    }

    public static EnumC7545c valueOf(String str) {
        return (EnumC7545c) Enum.valueOf(EnumC7545c.class, str);
    }

    public static EnumC7545c[] values() {
        return (EnumC7545c[]) f28797h.clone();
    }

    public /* synthetic */ EnumC7545c(String str, int i10, a aVar) {
        this(str, i10);
    }
}
