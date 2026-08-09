#!/bin/sh

module=aesdchar
device=aesdchar
mode="664"

case "$1" in
  start)
    if grep -q '^staff:' /etc/group; then
        group="staff"
    else
        group="wheel"
    fi

    insmod /lib/modules/$(uname -r)/extra/${module}.ko || exit 1

    major=$(awk "\$2==\"$module\" {print \$1}" /proc/devices)
    rm -f /dev/${device}
    mknod /dev/${device} c $major 0
    chgrp $group /dev/${device} 2>/dev/null || true
    chmod $mode /dev/${device}
    ;;
  stop)
    rmmod $module || exit 1
    rm -f /dev/${device}
    ;;
esac
exit 0