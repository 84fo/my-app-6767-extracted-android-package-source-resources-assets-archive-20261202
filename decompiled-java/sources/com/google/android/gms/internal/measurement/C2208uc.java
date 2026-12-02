package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.uc */
/* JADX INFO: loaded from: classes.dex */
public final class C2208uc {

    /* JADX INFO: renamed from: a */
    public static final char[] f8935a;

    static {
        char[] cArr = new char[80];
        f8935a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static String m11255a(InterfaceC2172sc interfaceC2172sc, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        m11257c(interfaceC2172sc, sb2, 0);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static void m11256b(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m11256b(sb2, i10, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m11256b(sb2, i10, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        m11258d(i10, sb2);
        if (!str.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Character.toLowerCase(str.charAt(0)));
            for (int i11 = 1; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (Character.isUpperCase(cCharAt)) {
                    sb3.append("_");
                }
                sb3.append(Character.toLowerCase(cCharAt));
            }
            str = sb3.toString();
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            AbstractC2043la abstractC2043la = AbstractC2043la.f8558b;
            sb2.append(C2083nd.m11015a(new C2024ka(((String) obj).getBytes(C2207ub.f8933a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC2043la) {
            sb2.append(": \"");
            sb2.append(C2083nd.m11015a((AbstractC2043la) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC2025kb) {
            sb2.append(" {");
            m11257c((AbstractC2025kb) obj, sb2, i10 + 2);
            sb2.append("\n");
            m11258d(i10, sb2);
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj);
            return;
        }
        int i12 = i10 + 2;
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        m11256b(sb2, i12, "key", entry.getKey());
        m11256b(sb2, i12, "value", entry.getValue());
        sb2.append("\n");
        m11258d(i10, sb2);
        sb2.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    /* JADX INFO: renamed from: c */
    public static void m11257c(InterfaceC2172sc interfaceC2172sc, StringBuilder sb2, int i10) {
        int i11;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = interfaceC2172sc.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i12 = 0;
        while (true) {
            i11 = 3;
            if (i12 >= length) {
                break;
            }
            Method method3 = declaredMethods[i12];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i12++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i11);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                m11256b(sb2, i10, strSubstring.substring(0, strSubstring.length() - 4), AbstractC2025kb.m10771v(method2, interfaceC2172sc, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m11256b(sb2, i10, strSubstring.substring(0, strSubstring.length() - 3), AbstractC2025kb.m10771v(method, interfaceC2172sc, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM10771v = AbstractC2025kb.m10771v(method4, interfaceC2172sc, new Object[0]);
                    if (method5 == null) {
                        if (objM10771v instanceof Boolean) {
                            if (((Boolean) objM10771v).booleanValue()) {
                                m11256b(sb2, i10, strSubstring, objM10771v);
                            }
                        } else if (objM10771v instanceof Integer) {
                            if (((Integer) objM10771v).intValue() != 0) {
                                m11256b(sb2, i10, strSubstring, objM10771v);
                            }
                        } else if (objM10771v instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objM10771v).floatValue()) != 0) {
                                m11256b(sb2, i10, strSubstring, objM10771v);
                            }
                        } else if (!(objM10771v instanceof Double)) {
                            if (objM10771v instanceof String) {
                                zEquals = objM10771v.equals(BuildConfig.FLAVOR);
                            } else if (objM10771v instanceof AbstractC2043la) {
                                zEquals = objM10771v.equals(AbstractC2043la.f8558b);
                            } else if (objM10771v instanceof InterfaceC2172sc) {
                                if (objM10771v != ((InterfaceC2172sc) objM10771v).mo10780i()) {
                                    m11256b(sb2, i10, strSubstring, objM10771v);
                                }
                            } else if (!(objM10771v instanceof Enum) || ((Enum) objM10771v).ordinal() != 0) {
                                m11256b(sb2, i10, strSubstring, objM10771v);
                            }
                            if (!zEquals) {
                                m11256b(sb2, i10, strSubstring, objM10771v);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objM10771v).doubleValue()) != 0) {
                            m11256b(sb2, i10, strSubstring, objM10771v);
                        }
                    } else if (((Boolean) AbstractC2025kb.m10771v(method5, interfaceC2172sc, new Object[0])).booleanValue()) {
                        m11256b(sb2, i10, strSubstring, objM10771v);
                    }
                }
            }
            i11 = 3;
        }
        if (interfaceC2172sc instanceof AbstractC1969hb) {
            Iterator itM10030c = ((AbstractC1969hb) interfaceC2172sc).zzb.m10030c();
            if (itM10030c.hasNext()) {
                throw null;
            }
        }
        C2137qd c2137qd = ((AbstractC2025kb) interfaceC2172sc).zzc;
        if (c2137qd != null) {
            c2137qd.m11116j(sb2, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m11258d(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(f8935a, 0, i11);
            i10 -= i11;
        }
    }
}
