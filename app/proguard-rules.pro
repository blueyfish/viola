# SPDX-FileCopyrightText: Tipz Team
# SPDX-License-Identifier: Apache-2.0

-keepclassmembernames class tipz.** {
    *;
}
-assumenosideeffects class android.util.Log {
    public static int d(...);
    public static int v(...);
    public static int i(...);
#    public static int w(...);
#    public static int e(...);
#    public static int wtf(...);
}
