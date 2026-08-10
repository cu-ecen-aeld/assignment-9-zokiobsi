LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"


SRC_URI = " \
    git://git@github.com/cu-ecen-aeld/assignment-7-zokiobsi.git;protocol=ssh;branch=master \
    file://scull-start-stop.sh \
"
PV = "1.0+git${SRCPV}"
SRCREV = "caa1148054e1b4238952682a95af2901649a6a61"

inherit module
inherit update-rc.d

S = "${WORKDIR}/git"
EXTRA_OEMAKE += " \
    -C ${STAGING_KERNEL_DIR} \
    M=${S}/scull \
    KCFLAGS=-I${S}/include \
"


INITSCRIPT_NAME = "scull-start-stop.sh"
INITSCRIPT_PARAMS = "defaults 90 10"

do_install:append() {
    install -d ${D}${sysconfdir}/init.d

    install -m 0755 ${WORKDIR}/scull-start-stop.sh \
        ${D}${sysconfdir}/init.d/scull-start-stop.sh
}

FILES:${PN} += "${sysconfdir}/init.d/scull-start-stop.sh"