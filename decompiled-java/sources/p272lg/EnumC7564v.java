package p272lg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: lg.v */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EnumC7564v {

    /* JADX INFO: renamed from: a */
    public static final EnumC7564v f28863a = new a("DEFAULT", 0);

    /* JADX INFO: renamed from: b */
    public static final EnumC7564v f28864b = new EnumC7564v("STRING", 1) { // from class: lg.v.b
        {
            a aVar = null;
        }
    };

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ EnumC7564v[] f28865c = m31379a();

    /* JADX INFO: renamed from: lg.v$a */
    public final enum a extends EnumC7564v {
        public a(String str, int i10) {
            super(str, i10, null);
        }
    }

    public EnumC7564v(String str, int i10) {
        super(str, i10);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ EnumC7564v[] m31379a() {
        return new EnumC7564v[]{f28863a, f28864b};
    }

    public static EnumC7564v valueOf(String str) {
        return (EnumC7564v) Enum.valueOf(EnumC7564v.class, str);
    }

    public static EnumC7564v[] values() {
        return (EnumC7564v[]) f28865c.clone();
    }

    public /* synthetic */ EnumC7564v(String str, int i10, a aVar) {
        this(str, i10);
    }
}
