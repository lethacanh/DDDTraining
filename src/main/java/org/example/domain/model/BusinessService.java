package org.example.domain.model;

class UserService {
    UserRepository userRepository;

    public String registerUser(String name){
        // do some validation
        var save = userRepository.save(User.from(name));
        return save.id();
    }
    public Result getUser(String id){
        return userRepository.getById(id);
    }

//    public Result registerUserEnergyBill (){
//        return null;
//    }
}

class EnergyService {
    public Result installEnergyMonitor (){
        return null;
    }
}


















class Result extends Object{}