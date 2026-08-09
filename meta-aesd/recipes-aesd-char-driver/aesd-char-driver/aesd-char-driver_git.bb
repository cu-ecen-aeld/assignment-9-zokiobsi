# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

# WARNING: the following LICENSE and LIC_FILES_CHKSUM values are best guesses - it is
# your responsibility to verify that the values are complete and correct.
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

inherit module
inherit update-rc.d

SRC_URI = "git://git@github.com/zokiobsi/-aesd-assignment3-zokiobsi.git;protocol=ssh;branch=master \
           file://aesd-mod-start-stop.sh \
          "

# Modify these as desired
PV = "1.0+git${SRCPV}"
SRCREV = "1fee12065337bac77aad4b4d249a0484f7138358"

S = "${WORKDIR}/git/aesd-char-driver"

EXTRA_OEMAKE += " -C ${STAGING_KERNEL_DIR} M=${S}"

# The inherit of module.bbclass will automatically name module packages with
# "kernel-module-" prefix as required by the oe-core build environment.

RPROVIDES:${PN} += "kernel-module-aesdchar"

ALLOW_EMPTY:${PN} = "1"
INITSCRIPT_NAME = "aesd-mod-start-stop.sh"
INITSCRIPT_PARAMS = "defaults 90 10"

do_install:append() {
	install -d ${D}${sysconfdir}/init.d
	install -m 755 ${WORKDIR}/aesd-mod-start-stop.sh ${D}${sysconfdir}/init.d
}

FILES:${PN} += "${sysconfdir}/init.d/aesd-mod-start-stop.sh"