# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Calendar Versioning](https://calver.org/) of
the following form: YYYY.0M.0D.

## 2026.11.12

### Added

- Designed a `Roman Numeral` component
- Designed a `Map` component
- Designed a `Matrix` component

## 2026.12.07

### Added

- added a prototype file at `src\BankAccountProto.java`
- finished `02` part of the `doc`

### Changed

- Changed project scope to make a simple bank account model

## 2026.12.07 11.03 am

### Added

- added the BankAccountKernal and the BankAccount interface
- added the methods in each interface (deposit, widthdraw, tranfer, canTransfer)

## 2026.12.07 3:10pm

### Added

- added the `BankAccountSecondary` to implement the declared methods in `BankAccount` interafce

## 2026.12.07 3:42pm

### Added

- added the `BankAccount1` file to implement the kernal and  standared stuff from the standard component

## 2026.12.07 3:42pm

### Added

- added tests in `tests` folder to test the astract class and secondary methods
- added 2 demods in `src` for demos

### Changed

- in `BankAccountSecondary.java`, changed the `equals()` method from comparing 2 double values directly,
to `Math.abs(a - b) < 0.01`, as I don't want to deal with`Double.compare()` which requires small delta comparison,
and people (hopefully) won't realize of less then a cent of their bank account is rounded off due to software design

## 2026.12.07 5:12 pm

### Added

- 06 reflection questions
